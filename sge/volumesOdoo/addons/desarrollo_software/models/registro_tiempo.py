# -*- coding: utf-8 -*-

from odoo import models, fields, api


class registro_tiempo(models.Model):
    _name = 'desarrollo_software.registro_tiempo'
    _description = 'desarrollo_software.registro_tiempo'

    fecha_trabajo = fields.Date()
    horas_registradas = fields.Integer()
    descripcion_trabajo = fields.Char()
    coste_registro = fields.Float()

    desarrollador_id = fields.Many2one(
        'desarrollo_software.desarrollador',
    )

    tarea_id = fields.Many2one(
        'desarrollo_software.tarea',
    )