# -*- coding: utf-8 -*-

from odoo import models, fields, api


class socio(models.Model):
    _name = 'biblioteca.socio'
    _description = 'biblioteca.socio'

    name = fields.Char()
    email = fields.Char()
    telefono = fields.Char()

    prestamo_id = fields.One2many(
        comodel_name='biblioteca.prestamo',
        inverse_name='socio_id',
        string='prestamos'
    )
