# -*- coding: utf-8 -*-

from odoo import models, fields, api

class alumno(models.Model):
    _name = 'academia.alumno'
    _description = 'academia.alumno'
    _sql_constaints = [
        'unique_name','unique(dni)','El dni debe ser unico'
    ]

    name = fields.Char()
    dni = fields.Char()
    email = fields.Char()

    matriculas_id = fields.One2many(
        comodel_name ='academia.matricula',
        inverse_name = 'alumno_id',
        string = 'matriculas'
    )
