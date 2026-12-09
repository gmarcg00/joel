# -*- coding: utf-8 -*-

# from odoo import models, fields, api


# class hospital_veterinario(models.Model):
#     _name = 'hospital_veterinario.hospital_veterinario'
#     _description = 'hospital_veterinario.hospital_veterinario'

#     name = fields.Char()
#     value = fields.Integer()
#     value2 = fields.Float(compute="_value_pc", store=True)
#     description = fields.Text()
#
#     @api.depends('value')
#     def _value_pc(self):
#         for record in self:
#             record.value2 = float(record.value) / 100
